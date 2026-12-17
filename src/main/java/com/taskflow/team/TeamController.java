package com.taskflow.team;

import com.taskflow.team.TeamDtos.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/members")
public class TeamController {

    private final TeamService service;

    public TeamController(TeamService service) {
        this.service = service;
    }

    // TEMPORAIRE : l'id de l'utilisateur vient d'un en-tête pour tester avec Postman.
    // Quand le JWT de votre binôme sera prêt, on le remplacera par l'utilisateur authentifié.

    @GetMapping
    public List<MemberResponse> list(@PathVariable Long projectId,
                                     @RequestHeader("X-User-Id") Long me) {
        return service.list(projectId, me);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse add(@PathVariable Long projectId,
                              @Valid @RequestBody AddMemberRequest body,
                              @RequestHeader("X-User-Id") Long me) {
        return service.add(projectId, body.email(), me);
    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long projectId,
                       @PathVariable Long userId,
                       @RequestHeader("X-User-Id") Long me) {
        service.remove(projectId, userId, me);
    }
}